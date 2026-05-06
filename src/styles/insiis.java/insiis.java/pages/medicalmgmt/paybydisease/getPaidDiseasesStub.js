//ODA Generated JavaScript Stub for PayByDiseaseVS.java.getPaidDiseases
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPaidDiseasesStub.js"></script>
function getPaidDiseases(aaz308,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz308 = aaz308;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/paybydisease/GetPaidDiseasesAction.do?method=getPaidDiseases',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

