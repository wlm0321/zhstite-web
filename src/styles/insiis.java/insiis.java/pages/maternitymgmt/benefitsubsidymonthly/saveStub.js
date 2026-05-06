//ODA Generated JavaScript Stub for BenefitMonthlyVS.java.save
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveStub.js"></script>
function save(msg,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.msg = msg;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitsubsidymonthly/SaveAction.do?method=save',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

