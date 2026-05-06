//ODA Generated JavaScript Stub for BenfitconfirmResignAgainVS.java.retrieveHisPayInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retrieveHisPayInfoStub.js"></script>
function retrieveHisPayInfo(aac001,eaz047,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eaz047 = eaz047;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/benfitconfirmresignagain/RetrieveHisPayInfoAction.do?method=retrieveHisPayInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

