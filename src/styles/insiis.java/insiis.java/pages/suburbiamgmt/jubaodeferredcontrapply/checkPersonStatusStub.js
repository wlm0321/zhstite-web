//ODA Generated JavaScript Stub for JuBaoDeferredcontrApplyVS.java.checkPersonStatus
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonStatusStub.js"></script>
function checkPersonStatus(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/jubaodeferredcontrapply/CheckPersonStatusAction.do?method=checkPersonStatus',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

