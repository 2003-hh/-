from pathlib import Path
import re

PROJECT = Path(__file__).resolve().parents[1]
CONTROLLERS = PROJECT / "mall-service/src/main/java/com/teachdemo/ecommerce/controller"
RETAINED = {
    "GET /api/products", "GET /api/products/{id}",
    "GET /api/orders/{orderNo}", "GET /api/after-sale/requests",
    "GET /api/course-debug/users/{userId}/order-context", "POST /api/users/demo",
}


def routes_in_source():
    routes = set()
    for file in CONTROLLERS.glob("*Controller.java"):
        source = file.read_text(encoding="utf-8-sig")
        base = re.search(r'@RequestMapping\("(/api/[^"]+)"\)', source)
        if base:
            for method, path in re.findall(r'@(Get|Post|Patch|Put|Delete)Mapping(?:\("([^"]*)"\))?', source):
                routes.add(f"{method.upper()} {base[1]}{path}")
    return routes


if __name__ == "__main__":
    actual = routes_in_source()
    assert actual == RETAINED, (sorted(RETAINED - actual), sorted(actual - RETAINED))
    expected = set(Path(__file__).with_name("routes.txt").read_text(encoding="utf-8-sig").splitlines())
    assert actual == expected, "Route inventory differs from Java controllers"
    print(f"{len(actual)} retained API operations match the inventory")
