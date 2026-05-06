//ODA Generated JavaScript Stub for ChangHaiYiYuanMuLuPiPeiVS.java.searchMedicine
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="searchMedicineStub.js"></script>
function searchMedicine(searchText,start,limit,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.searchText = searchText;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/changhaiyiyuanmulupipei/SearchMedicineAction.do?method=searchMedicine',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

