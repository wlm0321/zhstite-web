//ODA Generated JavaScript Stub for JubaoFuneralSubsidyListVS.java.findAaa038
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findAaa038Stub.js"></script>
function findAaa038(aae031,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aae031 = aae031;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/jubaofuneralsubsidylist/FindAaa038Action.do?method=findAaa038',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

