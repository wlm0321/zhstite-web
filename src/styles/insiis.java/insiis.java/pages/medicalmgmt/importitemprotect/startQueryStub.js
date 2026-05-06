//ODA Generated JavaScript Stub for ImportItemProtectVS.java.startQuery
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="startQueryStub.js"></script>
function startQuery(pimdto,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.pimdto = pimdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/importitemprotect/StartQueryAction.do?method=startQuery',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

