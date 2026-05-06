//ODA Generated JavaScript Stub for BenefitMonthlyVerifyVS.java.query0
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="query0Stub.js"></script>
function query0(hql,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.hql = hql;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/maternitymgmt/benefitsubsidymonthlyverify/Query0Action.do?method=query0',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

