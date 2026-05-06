//ODA Generated JavaScript Stub for CutInsureVS.java.getUnitsInfo
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getUnitsInfoStub.js"></script>
function getUnitsInfo(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/insuredmgmt/terminatereg/GetUnitsInfoAction.do?method=getUnitsInfo',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

