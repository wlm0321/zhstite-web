//ODA Generated JavaScript Stub for PrintRetireespayrollVS.java.canEnjoyFixBenefit
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="canEnjoyFixBenefitStub.js"></script>
function canEnjoyFixBenefit(aac001,start,end,yn,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.end = end;
  ODA_TRANSMIT_OBJECT.yn = yn;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/printpaycertificate/CanEnjoyFixBenefitAction.do?method=canEnjoyFixBenefit',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

