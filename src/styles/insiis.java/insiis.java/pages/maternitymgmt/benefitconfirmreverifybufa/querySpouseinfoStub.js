//ODA Generated JavaScript Stub for BenefitConfirmBuFaVS.java.querySpouseinfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="querySpouseinfoStub.js"></script>
function querySpouseinfo(eac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac001 = eac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitconfirmbufa/QuerySpouseinfoAction.do?method=querySpouseinfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

