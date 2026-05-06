//ODA Generated JavaScript Stub for EndInsure_xsVS.java.findPersonInsureInfoEnd
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findPersonInsureInfoEndStub.js"></script>
function findPersonInsureInfoEnd(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/xianshangylzy/terminatereg/FindPersonInsureInfoEndAction.do?method=findPersonInsureInfoEnd',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

