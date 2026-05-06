//ODA Generated JavaScript Stub for InsureVS3.java.getLastInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getLastInfoStub.js"></script>
function getLastInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/ruralmgmt/insurereg3/GetLastInfoAction.do?method=getLastInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

