//ODA Generated JavaScript Stub for BenefitVerifyVS.java.querySum
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="querySumStub.js"></script>
function querySum(querytj,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.querytj = querytj;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitqueryverify/QuerySumAction.do?method=querySum',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

