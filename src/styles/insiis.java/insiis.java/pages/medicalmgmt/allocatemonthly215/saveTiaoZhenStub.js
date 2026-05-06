//ODA Generated JavaScript Stub for AllocateMonthly215VS.java.saveTiaoZhen
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="saveTiaoZhenStub.js"></script>
function saveTiaoZhen(amdto,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.amdto = amdto;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/medicalmgmt/allocatemonthly215/SaveTiaoZhenAction.do?method=saveTiaoZhen',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

