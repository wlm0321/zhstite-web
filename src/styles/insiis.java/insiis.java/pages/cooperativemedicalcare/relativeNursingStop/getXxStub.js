//ODA Generated JavaScript Stub for RelativeNursingStopVS.java.getXx
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getXxStub.js"></script>
function getXx(aae135,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae135 = aae135;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/cooperativemedicalcare/relativeNursingStop/GetXxAction.do?method=getXx',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

