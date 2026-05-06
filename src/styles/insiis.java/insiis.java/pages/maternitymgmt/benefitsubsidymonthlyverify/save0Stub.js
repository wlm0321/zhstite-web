//ODA Generated JavaScript Stub for BenefitMonthlyVerifyVS.java.save0
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="save0Stub.js"></script>
function save0(aaz3081,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz3081 = aaz3081;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitsubsidymonthlyverify/Save0Action.do?method=save0',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

