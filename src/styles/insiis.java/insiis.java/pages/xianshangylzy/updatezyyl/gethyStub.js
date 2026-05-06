//ODA Generated JavaScript Stub for UpdatezyylVS.java.gethy
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="gethyStub.js"></script>
function gethy(aaz308,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz308 = aaz308;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/xianshangylzy/updatezyyl/GethyAction.do?method=gethy',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

