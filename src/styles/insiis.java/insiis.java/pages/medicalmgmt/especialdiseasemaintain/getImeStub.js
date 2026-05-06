//ODA Generated JavaScript Stub for EspecialDiseaseMaintainVS.java.getIme
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getImeStub.js"></script>
function getIme(ekz021,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ekz021 = ekz021;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/especialdiseasemaintain/GetImeAction.do?method=getIme',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

