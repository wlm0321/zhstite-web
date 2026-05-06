//ODA Generated JavaScript Stub for InjuryListVerifyVS.java.findAcountInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findAcountInfoStub.js"></script>
function findAcountInfo(medDTO,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.medDTO = medDTO;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/treatmentcatalog/FindAcountInfoAction.do?method=findAcountInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

