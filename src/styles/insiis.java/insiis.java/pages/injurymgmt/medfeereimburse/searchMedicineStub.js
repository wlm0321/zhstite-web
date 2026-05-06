//ODA Generated JavaScript Stub for MedFeeReimburseVS.java.searchMedicine
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="searchMedicineStub.js"></script>
function searchMedicine(searchText,start,limit,succfun,failfun){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.searchText = searchText;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/injurymgmt/medfeereimburse/SearchMedicineAction.do?method=searchMedicine',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun);
}

