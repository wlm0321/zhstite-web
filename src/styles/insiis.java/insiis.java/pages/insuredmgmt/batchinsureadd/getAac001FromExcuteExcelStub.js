//ODA Generated JavaScript Stub for BatchInsureAddVS.java.getAac001FromExcuteExcel
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getAac001FromExcuteExcelStub.js"></script>
function getAac001FromExcuteExcel(ab02Data,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.ab02Data = ab02Data;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/batchinsureadd/GetAac001FromExcuteExcelAction.do?method=getAac001FromExcuteExcel',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

