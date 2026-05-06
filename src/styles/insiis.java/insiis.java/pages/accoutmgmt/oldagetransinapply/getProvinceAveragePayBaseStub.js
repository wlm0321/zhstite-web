//ODA Generated JavaScript Stub for OldageTransinApplyVS.java.getProvinceAveragePayBase
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getProvinceAveragePayBaseStub.js"></script>
function getProvinceAveragePayBase(year,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.year = year;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/accoutmgmt/oldagetransinapply/GetProvinceAveragePayBaseAction.do?method=getProvinceAveragePayBase',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

