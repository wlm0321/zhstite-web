//ODA Generated JavaScript Stub for BenefitTransInVS.java.retriveAjc151
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="retriveAjc151Stub.js"></script>
function retriveAjc151(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/benefittransin/RetriveAjc151Action.do?method=retriveAjc151',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

