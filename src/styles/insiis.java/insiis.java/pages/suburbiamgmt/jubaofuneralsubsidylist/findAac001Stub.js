//ODA Generated JavaScript Stub for JubaoFuneralSubsidyListVS.java.findAac001
//Insert following javascript code to invoke this method:
//<script type="text/javascript" src="findAac001Stub.js"></script>
function findAac001(aac001,succfun,failfun,asynchronous,isMask){
  var ODA_TRANSMIT_OBJECT = {};
  ODA_TRANSMIT_OBJECT.aac001 = aac001;
  odin.Ajax.request(contextPath+'/com/insigma/siis/local/module/suburbiamgmt/jubaofuneralsubsidylist/FindAac001Action.do?method=findAac001',
	  			{_ODA_TRANSMIT_OBJECT:odin.encode(ODA_TRANSMIT_OBJECT)},succfun,failfun,asynchronous,isMask);
}

