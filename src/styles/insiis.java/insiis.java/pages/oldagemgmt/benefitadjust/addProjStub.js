//ODA Generated JavaScript Stub for BenefitAdjustVS.java.addProj
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="addProjStub.js"></script>
function addProj(eae003,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eae003 = eae003;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/oldagemgmt/benefitadjust/AddProjAction.do?method=addProj',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

