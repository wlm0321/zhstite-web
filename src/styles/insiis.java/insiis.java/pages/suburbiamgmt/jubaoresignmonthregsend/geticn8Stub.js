//ODA Generated JavaScript Stub for JubaoResignMonthRegSendVS.java.geticn8
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="geticn8Stub.js"></script>
function geticn8(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/jubaoresignmonthregsend/Geticn8Action.do?method=geticn8',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

