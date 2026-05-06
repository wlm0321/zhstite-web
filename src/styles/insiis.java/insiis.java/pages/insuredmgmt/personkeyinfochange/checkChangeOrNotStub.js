//ODA Generated JavaScript Stub for PersonKeyInfoChangeVS.java.checkChangeOrNot
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkChangeOrNotStub.js"></script>
function checkChangeOrNot(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/personkeyinfochange/CheckChangeOrNotAction.do?method=checkChangeOrNot',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

