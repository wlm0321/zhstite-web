//ODA Generated JavaScript Stub for landpaymenttwoVS.java.load
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="loadStub.js"></script>
function load(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/fundcollection/landpaymenttwo/LoadAction.do?method=load',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

