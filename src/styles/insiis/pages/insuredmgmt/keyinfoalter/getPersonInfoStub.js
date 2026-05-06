//ODA Generated JavaScript Stub for KeyInfoAlterVS.java.getPersonInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPersonInfoStub.js"></script>
function getPersonInfo(eac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac001 = eac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/keyinfoalter/GetPersonInfoAction.do?method=getPersonInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

