//ODA Generated JavaScript Stub for MedicaidVS.java.calculateAnnuities
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="calculateAnnuitiesStub.js"></script>
function calculateAnnuities(eac155,ekc094,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eac155 = eac155;
  ODA_TRANSMIT_OBJECT.ekc094 = ekc094;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/dependantmgmt/medicaid/CalculateAnnuitiesAction.do?method=calculateAnnuities',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

