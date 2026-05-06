//ODA Generated JavaScript Stub for EnterprisealterVS.java.getEnterpriseaInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getEnterpriseaInfoStub.js"></script>
function getEnterpriseaInfo(aab001n,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aab001n = aab001n;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterprisealter/GetEnterpriseaInfoAction.do?method=getEnterpriseaInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

