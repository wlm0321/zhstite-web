//ODA Generated JavaScript Stub for BenefitMonthlyVS.java.save0
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="save0Stub.js"></script>
function save0(msg,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.msg = msg;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitsubsidymonthly/Save0Action.do?method=save0',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

