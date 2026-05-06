//ODA Generated JavaScript Stub for UploadBenefitVS.java.getBenefitInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getBenefitInfoStub.js"></script>
function getBenefitInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/bzdupload/GetBenefitInfoAction.do?method=getBenefitInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

