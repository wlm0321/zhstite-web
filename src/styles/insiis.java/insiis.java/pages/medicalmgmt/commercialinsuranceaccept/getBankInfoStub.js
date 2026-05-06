//ODA Generated JavaScript Stub for ComInsAcceptVS.java.getBankInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBankInfoStub.js"></script>
function getBankInfo(aac001,eaz050,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eaz050 = eaz050;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/commercialinsuranceaccept/GetBankInfoAction.do?method=getBankInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

