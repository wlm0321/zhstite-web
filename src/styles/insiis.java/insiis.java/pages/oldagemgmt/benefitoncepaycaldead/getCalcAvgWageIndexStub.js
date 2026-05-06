//ODA Generated JavaScript Stub for BenefitOncePayCalDeadVS.java.getCalcAvgWageIndex
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getCalcAvgWageIndexStub.js"></script>
function getCalcAvgWageIndex(aac001,aae042,eac044,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.aae042 = aae042;
  ODA_TRANSMIT_OBJECT.eac044 = eac044;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitoncepaycaldead/GetCalcAvgWageIndexAction.do?method=getCalcAvgWageIndex',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

