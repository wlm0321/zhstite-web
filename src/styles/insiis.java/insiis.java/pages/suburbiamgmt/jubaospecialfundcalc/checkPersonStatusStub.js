//ODA Generated JavaScript Stub for JubaoSpecialFundCalcVS.java.checkPersonStatus
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkPersonStatusStub.js"></script>
function checkPersonStatus(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/jubaospecialfundcalc/CheckPersonStatusAction.do?method=checkPersonStatus',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

