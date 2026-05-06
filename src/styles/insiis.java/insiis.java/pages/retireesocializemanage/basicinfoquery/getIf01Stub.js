//ODA Generated JavaScript Stub for BasicInfoQueryVS.java.getIf01
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getIf01Stub.js"></script>
function getIf01(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/retireesocializemanage/basicinfoquery/GetIf01Action.do?method=getIf01',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

