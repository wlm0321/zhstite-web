//ODA Generated JavaScript Stub for BenefitMonthlyVerifyVS.java.save1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="save1Stub.js"></script>
function save1(aaz3081,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz3081 = aaz3081;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitsubsidymonthlyverify/Save1Action.do?method=save1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

