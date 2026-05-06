//ODA Generated JavaScript Stub for QmcbReissueVs.java.getInfo2
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="getInfo2Stub.js"></script>
function getInfo2(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/Qmcb/reissue/GetInfo2Action.do?method=getInfo2',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

