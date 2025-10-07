<%@ page language="java" contentType="text/html; charset=UTF-8"
pageEncoding="UTF-8"%> <%@ taglib prefix="c"
uri="http://java.sun.com/jsp/jstl/core" %> <%@ taglib prefix="form"
uri="http://www.springframework.org/tags/form"%>

<!DOCTYPE html>
<html lang="en">
  <head>
    <meta charset="UTF-8" />
    <meta name="viewport" content="width=device-width, initial-scale=1.0" />
    <link
      href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.8/dist/css/bootstrap.min.css"
      rel="stylesheet"
      integrity="sha384-sRIl4kxILFvY47J16cr9ZwB07vP4J8+LH7qKQnuqkuIAvNWLzeN8tE5YBujZqJLB"
      crossorigin="anonymous"
    />
    <title>Hola</title>
  </head>
  <body>
    <section class="container">
      <div class="row">
        <form:form
          action="/procesa/registro"
          method="POST"
          modelAttribute="nuevoUsuario"
          class="col-6"
        >
          <div >
            <form:label class="form-label" path="nombreUsuario"> Nombre de Usuario: </form:label>
            <form:input class="form-control" path="nombreUsuario" type="text" />
            <form:errors
              class="text-danger"
              path="nombreUsuario"
            />
          </div>
          <div>
            <form:label class="form-label" path="nombre"> Nombre: </form:label>
            <form:input class="form-control" path="nombre" type="text" />
            <form:errors
              class="text-danger"
              path="nombre"
            />
          </div>

          <div>
            <form:label class="form-label" path="apellido">
              Apellido:
            </form:label>
            <form:input class="form-control" path="apellido" type="text" />
            <form:errors
              class="text-danger"
              path="apellido"
            />
          </div>

          <div>
            <form:label class="form-label" path="correo"> Correo: </form:label>
            <form:input class="form-control" path="correo" type="text" />
            <form:errors
              class="text-danger"
              path="correo"
            />
          </div>

          <div>
            <form:label class="form-label" path="contrasenia">
              Contraseña:
            </form:label>
            <form:input
              class="form-control"
              path="contrasenia"
              type="password"
            />
            <form:errors
              class="text-danger"
              path="contrasenia"
            />
          </div>

          <div>
            <form:label class="form-label" path="confirmarContrasenia">
              Confirmar contraseña:
            </form:label>
            <form:input
              class="form-control"
              path="confirmarContrasenia"
              type="password"
            />
            <form:errors
              class="text-danger"
              path="confirmarContrasenia"
            />
          </div>

          <button class="btn btn-success mt-2">Registro</button>
        </form:form>

        <form:form
          class="col-6"
          action="/procesar/login"
          method="POST"
          modelAttribute="loginUsuario"
        >
          <div>
            <form:label class="form-label" path="correo"> Correo: </form:label>
            <form:input class="form-control" path="correo" type="text" />
            <form:errors
              class="text-danger"
              path="correo"
            />
          </div>
          <div>
            <form:label class="form-label" path="contrasenia">
              Contraseña:
            </form:label>
            <form:input
              class="form-control"
              path="contrasenia"
              type="password"
            />
            <form:errors
              class="text-danger"
              path="contrasenia"
            />
          </div>
          <button class="btn btn-success mt-2">Login</button>
        </form:form>
      </div>
    </section>
  </body>
</html>
