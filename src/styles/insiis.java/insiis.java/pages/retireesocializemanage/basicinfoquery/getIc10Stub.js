//ODA Generated JavaScript Stub for BasicInfoQueryVS.java.getIc10
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getIc10Stub.js"></script>
function getIc10(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/retireesocializemanage/basicinfoquery/GetIc10Action.do?method=getIc10',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

