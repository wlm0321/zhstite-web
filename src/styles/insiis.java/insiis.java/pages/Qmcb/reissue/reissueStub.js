//ODA Generated JavaScript Stub for QmcbReissueVs.java.reissue
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="reissueStub.js"></script>
function reissue(eaj001,aac001,kind,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.eaj001 = eaj001;
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  ODA_TRANSMIT_OBJECT.kind = kind;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/Qmcb/reissue/ReissueAction.do?method=reissue',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

