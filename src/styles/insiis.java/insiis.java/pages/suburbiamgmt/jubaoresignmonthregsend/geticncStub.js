//ODA Generated JavaScript Stub for JubaoResignMonthRegSendVS.java.geticnc
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="geticncStub.js"></script>
function geticnc(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/jubaoresignmonthregsend/GeticncAction.do?method=geticnc',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

