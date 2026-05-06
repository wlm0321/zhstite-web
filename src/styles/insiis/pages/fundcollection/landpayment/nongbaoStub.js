//ODA Generated JavaScript Stub for LandPayMentVS.java.nongbao
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="nongbaoStub.js"></script>
function nongbao(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/landpayment/NongbaoAction.do?method=nongbao',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

