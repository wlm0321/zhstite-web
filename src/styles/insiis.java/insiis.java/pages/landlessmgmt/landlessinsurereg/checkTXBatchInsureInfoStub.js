//ODA Generated JavaScript Stub for LandlessInsureVS.java.checkTXBatchInsureInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="checkTXBatchInsureInfoStub.js"></script>
function checkTXBatchInsureInfo(list3Data,aaa121,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.list3Data = list3Data;
  ODA_TRANSMIT_OBJECT.aaa121 = aaa121;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/landlessmgmt/landlessinsurereg/CheckTXBatchInsureInfoAction.do?method=checkTXBatchInsureInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

