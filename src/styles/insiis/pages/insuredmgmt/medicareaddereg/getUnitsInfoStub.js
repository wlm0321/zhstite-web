//ODA Generated JavaScript Stub for MedicareAdderegVS.java.getUnitsInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getUnitsInfoStub.js"></script>
function getUnitsInfo(aaz001,eac066,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aaz001 = aaz001;
  ODA_TRANSMIT_OBJECT.eac066 = eac066;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/medicareaddereg/GetUnitsInfoAction.do?method=getUnitsInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

