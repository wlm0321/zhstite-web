//ODA Generated JavaScript Stub for BatchInsureTerminateVS.java.getAac001FromExcuteExcel
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAac001FromExcuteExcelStub.js"></script>
function getAac001FromExcuteExcel(ab02Data,aae140,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ab02Data = ab02Data;
  ODA_TRANSMIT_OBJECT.aae140 = aae140;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/batchinsureterminate/GetAac001FromExcuteExcelAction.do?method=getAac001FromExcuteExcel',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

