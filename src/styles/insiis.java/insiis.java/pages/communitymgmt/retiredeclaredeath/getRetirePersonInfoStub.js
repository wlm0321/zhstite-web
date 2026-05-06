//ODA Generated JavaScript Stub for RetireDeclareDeathVS.java.getRetirePersonInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getRetirePersonInfoStub.js"></script>
function getRetirePersonInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/communitymgmt/retiredeclaredeath/GetRetirePersonInfoAction.do?method=getRetirePersonInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

