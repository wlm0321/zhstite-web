//ODA Generated JavaScript Stub for BenefitConfirmVS.java.lastAcount
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="lastAcountStub.js"></script>
function lastAcount(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/newbenefitconfirm/LastAcountAction.do?method=lastAcount',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

