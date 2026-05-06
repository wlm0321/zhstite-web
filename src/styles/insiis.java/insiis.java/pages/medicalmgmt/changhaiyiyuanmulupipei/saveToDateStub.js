//ODA Generated JavaScript Stub for ChangHaiYiYuanMuLuPiPeiVS.java.saveToDate
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveToDateStub.js"></script>
function saveToDate(dto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.dto = dto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/changhaiyiyuanmulupipei/SaveToDateAction.do?method=saveToDate',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

