//ODA Generated JavaScript Stub for Enterbenefitreg1VS.java.calculateBenefit1
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateBenefit1Stub.js"></script>
function calculateBenefit1(aac001,eic009,eae007,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eic009 = eic009;
  ODA_TRANSMIT_OBJECT.eae007 = eae007;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/enterbenefitreg1/CalculateBenefit1Action.do?method=calculateBenefit1',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

