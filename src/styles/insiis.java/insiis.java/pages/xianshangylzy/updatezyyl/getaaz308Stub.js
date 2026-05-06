//ODA Generated JavaScript Stub for UpdatezyylVS.java.getaaz308
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getaaz308Stub.js"></script>
function getaaz308(aga001,aaz002,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aga001 = aga001;
  ODA_TRANSMIT_OBJECT.aaz002 = aaz002;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/xianshangylzy/updatezyyl/Getaaz308Action.do?method=getaaz308',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

