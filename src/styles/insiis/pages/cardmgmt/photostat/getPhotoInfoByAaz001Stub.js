//ODA Generated JavaScript Stub for PhotoStatVS.java.getPhotoInfoByAaz001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getPhotoInfoByAaz001Stub.js"></script>
function getPhotoInfoByAaz001(searchText,aaz001,aab019,aaz001_beg,aaz001_end,start,limit,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.searchText = searchText;
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.aab019 = aab019;
  ODA_TRANSMIT_OBJECT.aaz001_beg = aaz001_beg;
  ODA_TRANSMIT_OBJECT.aaz001_end = aaz001_end;
  ODA_TRANSMIT_OBJECT.start = start;
  ODA_TRANSMIT_OBJECT.limit = limit;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cardmgmt/photostat/GetPhotoInfoByAaz001Action.do?method=getPhotoInfoByAaz001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

