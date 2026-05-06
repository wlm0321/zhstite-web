//ODA Generated JavaScript Stub for BenefitverifilyVS.java.select
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="selectStub.js"></script>
function select(succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitverifily/SelectAction.do?method=select',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

