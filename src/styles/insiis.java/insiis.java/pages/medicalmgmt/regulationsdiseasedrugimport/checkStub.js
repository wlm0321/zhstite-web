//ODA Generated JavaScript Stub for RegulationDiseaseDrugImportVS.java.check
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkStub.js"></script>
function check(listData,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.listData = listData;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/regulationdiseasedrugimport/CheckAction.do?method=check',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

