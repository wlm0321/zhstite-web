//ODA Generated JavaScript Stub for BenefitOutputVS.java.calcUnemploymentCheck
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calcUnemploymentCheckStub.js"></script>
function calcUnemploymentCheck(aac001,eje001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.eje001 = eje001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/unemploymentmgmt/benefitoutput/CalcUnemploymentCheckAction.do?method=calcUnemploymentCheck',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

